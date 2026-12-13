package org.rose.sossos.api.controller;

import io.jmix.reports.entity.ReportOutputType;
import io.jmix.reports.runner.ReportRunner;
import io.jmix.reports.yarg.reporting.ReportOutputDocument;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.rose.sossos.report.PetVaccinationReport;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/** REST endpoint that generates and returns the Pet Tracker DOCX report. */
@RestController
@RequestMapping("/api/reports")
@Tag(name = "Reports", description = "Генерация отчетов по данным Pet Tracker")
public class ReportController {

    private static final String DOCX_MEDIA_TYPE =
            "application/vnd.openxmlformats-officedocument.wordprocessingml.document";

    private final ReportRunner reportRunner;

    public ReportController(ReportRunner reportRunner) {
        this.reportRunner = reportRunner;
    }

    @GetMapping(value = "/pets-vaccinations", produces = DOCX_MEDIA_TYPE)
    @Operation(
            summary = "Сформировать отчет по питомцам и вакцинациям",
            description = "Создает DOCX-документ с актуальными данными из таблиц PET и VACCINATION."
    )
    @ApiResponse(
            responseCode = "200",
            description = "Отчет успешно сформирован и возвращен как файл DOCX",
            content = @Content(
                    mediaType = DOCX_MEDIA_TYPE,
                    schema = @Schema(type = "string", format = "binary")
            )
    )
    public ResponseEntity<byte[]> generatePetsVaccinationsReport() {
        ReportOutputDocument document = reportRunner
                .byReportCode(PetVaccinationReport.REPORT_CODE)
                .withTemplateCode(PetVaccinationReport.TEMPLATE_CODE)
                .withOutputType(ReportOutputType.DOCX)
                .run();

        return ResponseEntity.ok()
                .contentType(MediaType.parseMediaType(DOCX_MEDIA_TYPE))
                .header(HttpHeaders.CONTENT_DISPOSITION,
                        "attachment; filename=\"pet-vaccination-register.docx\"")
                .body(document.getContent());
    }
}
