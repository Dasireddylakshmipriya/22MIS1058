// package com.example._MIS1058.repository;

// import com.example._MIS1058.model.Notification;
// import org.springframework.data.jpa.repository.JpaRepository;

// import java.util.List;

// public interface NotificationRepository extends JpaRepository<Notification, String> {

//     List<Notification> findByStudentId(Integer studentId);

//     List<Notification> findByStudentIdAndIsReadFalseOrderByCreatedAtDesc(Integer studentId);
// }