package com.restaurant.model.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 * Thực thể đại diện cho Nhật ký hoạt động (Activity Log) trong hệ thống.
 * Lưu trữ thông tin về người dùng, loại hành động và thời gian thực hiện.
 */
@Entity
@Table(name = "ActivityLog")
public class ActivityLog {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "action_time", nullable = false)
    private LocalDateTime actionTime;

    @Column(name = "action_user", nullable = false)
    private String actionUser;

    @Column(name = "action_type", nullable = false)
    private String actionType;

    @Column(name = "description")
    private String description;

    public ActivityLog() {
    }

    public ActivityLog(String actionUser, String actionType, String description) {
        this.actionTime = LocalDateTime.now();
        this.actionUser = actionUser;
        this.actionType = actionType;
        this.description = description;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public LocalDateTime getActionTime() {
        return actionTime;
    }

    public void setActionTime(LocalDateTime actionTime) {
        this.actionTime = actionTime;
    }

    public String getActionUser() {
        return actionUser;
    }

    public void setActionUser(String actionUser) {
        this.actionUser = actionUser;
    }

    public String getActionType() {
        return actionType;
    }

    public void setActionType(String actionType) {
        this.actionType = actionType;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    /**
     * Chuyển đổi thông tin log thành chuỗi định dạng dễ đọc.
     */
    @Override
    public String toString() {
        DateTimeFormatter dtf = DateTimeFormatter.ofPattern("HH:mm dd/MM/yyyy");
        String timeStr = actionTime != null ? actionTime.format(dtf) : "";
        return String.format("[%s] %s - %s: %s", actionType, timeStr, actionUser, description);
    }
}
