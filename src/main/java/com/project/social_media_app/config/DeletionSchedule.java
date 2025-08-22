package com.project.social_media_app.config;

import com.project.social_media_app.repository.UserRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.time.LocalDate;

@Component
@RequiredArgsConstructor
@Slf4j
public class DeletionSchedule {
    private final UserRepository userRepository;

    /**
     * Deletion will be at 3:00 AM everyday
     * As fewer users online, so deleting accounts won’t slow down the system
     */
    @Scheduled(cron = "0 0 3 * * *")
    @Transactional
    public void deleteExpiredAccounts() {
        LocalDate expirationDate = LocalDate.now().minusDays(30);
        int countOfDeletedAccount = userRepository.deleteAllExpiredAccounts(expirationDate);
        if (countOfDeletedAccount == 0) {
            log.info("No Deleted Accounts Today");
            return;
        }
        log.info("Deleted " + countOfDeletedAccount + " expired accounts.");
    }
}
