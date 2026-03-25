package org.example.studentassignment.controller;

import org.example.studentassignment.payload.request.MarksRequest;
import org.example.studentassignment.payload.response.ApiResponse;
import org.example.studentassignment.service.EvaluationService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/evaluation")
public class EvaluationController {

    private final EvaluationService evaluationService;

    public EvaluationController(EvaluationService evaluationService) {
        this.evaluationService = evaluationService;
    }

    // ===============================
    // TEACHER EVALUATE SUBMISSION
    // ===============================
    @PostMapping("/marks")
    public ApiResponse evaluate(@RequestBody MarksRequest request) {

        return new ApiResponse(
                true,
                evaluationService.evaluateSubmission(
                        request.getSubmissionId(),
                        request.getMarks(),
                        request.getRemarks()
                )
        );
    }
}
