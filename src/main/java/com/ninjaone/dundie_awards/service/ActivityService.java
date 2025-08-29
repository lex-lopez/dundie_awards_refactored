package com.ninjaone.dundie_awards.service;

import com.ninjaone.dundie_awards.model.Activity;
import com.ninjaone.dundie_awards.repository.ActivityRepository;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

@RequiredArgsConstructor
@Component
public class ActivityService {
    private final ActivityRepository activityRepository;

    public void logActivityEvent(HttpServletRequest request, HttpServletResponse response) {
        activityRepository.save(Activity.builder()
                .occuredAt(LocalDateTime.now())
                .event(request.getMethod())
                .url(request.getRequestURI())
                .status(String.valueOf(response.getStatus()))
                .build());
    }
}
