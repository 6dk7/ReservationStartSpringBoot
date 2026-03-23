package study.sorokin.reservation_system.reservations;

import jakarta.transaction.Transactional;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDate;
import java.util.List;

public interface ReservationRepository extends JpaRepository<ReservationEntity,Long> {

    @Transactional
    @Modifying
    @Query("UPDATE ReservationEntity u set u.status = :status WHERE u.id = :id")
    void setStatus(
            @Param("id") Long id,
            @Param("status") ReservationStatus reservationStatus
    );

    @Query("""
        SELECT r.id from ReservationEntity r 
                WHERE r.roomId = :roomId 
                AND :startDate < r.startDate 
                AND r.startDate < :endDate
                AND r.status = :status
        """)
    List<Long> findConflictReservationIds(
            @Param("roomId") Long roomId,
            @Param("startDate") LocalDate startDate,
            @Param("endDate") LocalDate endDate,
            @Param("status") ReservationStatus status
    );

    @Query("""
        SELECT r from ReservationEntity r 
            WHERE (:roomId IS NULL OR r.roomId = :roomId)
            AND (:userId IS NULL OR r.userId = :userId)
        """)
    List<ReservationEntity> seacrhAllByFilter(
            @Param("roomId") Long roomId,
            @Param("userId") Long userId,
            Pageable pageable
    );
}