package study.sorokin.reservation_system.reservations;

public record ReservationSeacrhFilter(
        Long roomId,
        Long userId,
        Integer pageSize,
        Integer pageNumber
) {
}
