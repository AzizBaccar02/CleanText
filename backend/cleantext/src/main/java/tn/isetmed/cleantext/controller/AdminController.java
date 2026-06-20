package tn.isetmed.cleantext.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.isetmed.cleantext.dto.FlaggedMessageDto;
import tn.isetmed.cleantext.dto.ModerationStatsDto;
import tn.isetmed.cleantext.service.AdminService;

import java.util.List;

@RestController
@RequestMapping("/api/admin")
@RequiredArgsConstructor
@CrossOrigin(origins = "http://localhost:4200")
public class AdminController {

    private final AdminService adminService;

    @GetMapping("/moderation-stats")
    public ModerationStatsDto getStats() {
        return adminService.getModerationStats();
    }

    // Pending toxic messages
    @GetMapping("/flagged")
    public List<FlaggedMessageDto> getPendingFlagged(){
        return adminService.getPendingFlaggedMEssages();
    }

    // Warn
    @PostMapping("/messages/{messageId}/warn")
    public void warnUser(@PathVariable Long messageId) {
        adminService.warnUser(messageId);
    }

    // Block
    @PostMapping("/messages/{messageId}/block")
    public void blockUser(@PathVariable Long messageId) {
        adminService.blockUser(messageId);
    }
}
