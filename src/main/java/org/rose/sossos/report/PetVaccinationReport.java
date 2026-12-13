package org.rose.sossos.report;

import io.jmix.core.UnconstrainedDataManager;
import io.jmix.core.entity.KeyValueEntity;
import io.jmix.reports.annotation.BandDef;
import io.jmix.reports.annotation.DataSetDef;
import io.jmix.reports.annotation.DataSetDelegate;
import io.jmix.reports.annotation.ReportDef;
import io.jmix.reports.annotation.TemplateDef;
import io.jmix.reports.entity.DataSetType;
import io.jmix.reports.entity.ReportOutputType;
import io.jmix.reports.yarg.loaders.ReportDataLoader;
import org.rose.sossos.entity.Pet;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 * Design-time Jmix Reports definition for the Pet Tracker application.
 * The report contains a summary, a list of pets and a list of vaccinations.
 */
@ReportDef(
        code = PetVaccinationReport.REPORT_CODE,
        name = "Реестр питомцев и вакцинаций",
        description = "Сводный отчет по питомцам, их владельцам и проведенным вакцинациям"
)
@TemplateDef(
        isDefault = true,
        code = PetVaccinationReport.TEMPLATE_CODE,
        filePath = "org/rose/sossos/report/pet-vaccination-register.docx",
        outputType = ReportOutputType.DOCX,
        outputNamePattern = "pet-vaccination-register.docx"
)
@BandDef(
        name = "Root",
        root = true,
        dataSets = @DataSetDef(name = "root", type = DataSetType.DELEGATE)
)
@BandDef(
        name = "Pets",
        parent = "Root",
        dataSets = @DataSetDef(name = "pets", type = DataSetType.DELEGATE)
)
@BandDef(
        name = "Vaccinations",
        parent = "Root",
        dataSets = @DataSetDef(name = "vaccinations", type = DataSetType.DELEGATE)
)
public class PetVaccinationReport {

    public static final String REPORT_CODE = "pet-vaccination-register";
    public static final String TEMPLATE_CODE = "PET_VACCINATION_DOCX";

    private static final DateTimeFormatter DATE_FORMAT = DateTimeFormatter.ofPattern("dd.MM.yyyy");
    private static final DateTimeFormatter DATE_TIME_FORMAT = DateTimeFormatter.ofPattern("dd.MM.yyyy HH:mm");

    private final UnconstrainedDataManager dataManager;

    public PetVaccinationReport(UnconstrainedDataManager dataManager) {
        this.dataManager = dataManager;
    }

    @DataSetDelegate(name = "root")
    public ReportDataLoader rootDataLoader() {
        return (reportQuery, parentBand, params) -> {
            Long petCount = dataManager.loadValue("select count(p) from Pet p", Long.class).one();
            Long vaccinationCount = dataManager.loadValue(
                    "select count(v) from Vaccination v", Long.class).one();

            Map<String, Object> row = new LinkedHashMap<>();
            row.put("generatedAt", LocalDateTime.now().format(DATE_TIME_FORMAT));
            row.put("petCount", petCount);
            row.put("vaccinationCount", vaccinationCount);
            return List.of(row);
        };
    }

    @DataSetDelegate(name = "pets")
    public ReportDataLoader petsDataLoader() {
        return (reportQuery, parentBand, params) -> {
            List<Pet> pets = dataManager.load(Pet.class)
                    .all()
                    .list();

            return pets.stream()
                    .map(pet -> {
                        Map<String, Object> row = new LinkedHashMap<>();
                        row.put("name", text(pet.getName()));
                        row.put("species", text(pet.getSpecies()));
                        row.put("breed", text(pet.getBreed()));
                        row.put("birthDate", date(pet.getBirthDate()));
                        row.put("gender", text(pet.getGender()));
                        row.put("ownerName", text(pet.getOwnerName()));
                        return row;
                    })
                    .toList();
        };
    }

    @DataSetDelegate(name = "vaccinations")
    public ReportDataLoader vaccinationsDataLoader() {
        return (reportQuery, parentBand, params) -> {
            List<KeyValueEntity> records = dataManager.loadValues("""
                            select p.name, v.vaccineName, v.vaccinationDate,
                                   v.nextVaccinationDate, v.veterinarian, v.notes
                            from Vaccination v
                            join v.pet p
                            order by v.vaccinationDate desc
                            """)
                    .properties("petName", "vaccineName", "vaccinationDate",
                            "nextVaccinationDate", "veterinarian", "notes")
                    .list();

            return records.stream()
                    .map(record -> {
                        Map<String, Object> row = new LinkedHashMap<>();
                        row.put("petName", text(record.getValue("petName")));
                        row.put("vaccineName", text(record.getValue("vaccineName")));
                        row.put("vaccinationDate", date(record.getValue("vaccinationDate")));
                        row.put("nextVaccinationDate", date(record.getValue("nextVaccinationDate")));
                        row.put("veterinarian", text(record.getValue("veterinarian")));
                        row.put("notes", text(record.getValue("notes")));
                        return row;
                    })
                    .toList();
        };
    }

    private static String text(Object value) {
        if (value == null) {
            return "—";
        }
        String result = value.toString().trim();
        return result.isEmpty() ? "—" : result;
    }

    private static String date(Object value) {
        if (value == null) {
            return "—";
        }
        if (value instanceof LocalDate localDate) {
            return localDate.format(DATE_FORMAT);
        }
        return text(value);
    }
}
