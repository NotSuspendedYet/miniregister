package ru.fa.miniregister.web;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import ru.fa.miniregister.service.CsvJobService;
import ru.fa.miniregister.service.JobInfo;

import java.util.UUID;

@RestController
@RequestMapping("/api/jobs")
public class JobRestController {

    private final CsvJobService csvJobs;

    public JobRestController(CsvJobService csvJobs) {
        this.csvJobs = csvJobs;
    }

    @PostMapping("/export")
    public ResponseEntity<JobInfo> startExport() {
        UUID jobId = csvJobs.startExportCsv();
        // 202 Accepted: запрос принят и обрабатывается асинхронно
        return ResponseEntity.accepted().body(csvJobs.getJob(jobId));
    }

    @PostMapping("/import")
    public ResponseEntity<JobInfo> startImport(@RequestParam String fileName) {
        UUID jobId = csvJobs.startImportCsv(fileName);
        return ResponseEntity.accepted().body(csvJobs.getJob(jobId));
    }

    @GetMapping("/{jobId}")
    public JobInfo getJob(@PathVariable UUID jobId) {
        return csvJobs.getJob(jobId);
    }
}
