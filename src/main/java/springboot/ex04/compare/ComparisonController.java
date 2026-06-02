package springboot.ex04.compare;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/api/compare")
public class ComparisonController {

    private final ComparisonReportService comparisonReportService;

    public ComparisonController(ComparisonReportService comparisonReportService) {
        this.comparisonReportService = comparisonReportService;
    }

    @GetMapping("/matrix")
    public Map<String, Object> matrix() {
        return Map.of("items", comparisonReportService.buildComparison());
    }

    @GetMapping("/report")
    public Map<String, Object> report() {
        return comparisonReportService.buildRecommendation();
    }
}

