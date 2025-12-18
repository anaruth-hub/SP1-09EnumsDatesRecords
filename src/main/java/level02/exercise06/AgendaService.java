package level02.exercise06;

import java.time.LocalDateTime;
import java.util.Comparator;
import java.util.List;

public final class AgendaService {

    private AgendaService() {
    }

    public static List<CuteAppointment> upcoming(List<CuteAppointment> all, LocalDateTime from) {
        return all.stream()
                .filter(appointment -> !appointment.when().isBefore(from))
                .sorted(Comparator.comparing(CuteAppointment::when))
                .toList();
    }
}
