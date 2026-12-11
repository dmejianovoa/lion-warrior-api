package co.edu.sena.lionwarrior.repository;

import co.edu.sena.lionwarrior.model.Appointment;
import co.edu.sena.lionwarrior.model.AppointmentStatus;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;
import java.util.Optional;

/** Acceso a la tabla appointments. */
public interface AppointmentRepository extends JpaRepository<Appointment, Integer> {

    // @EntityGraph: trae la cita junto con su cliente, barbero y servicios en una sola consulta,
    // en lugar de hacer una consulta extra por cada relación de cada cita (corrige DEF-11: problema N+1)

    // Todas las citas
    @Override
    @EntityGraph(attributePaths = {"user", "barber", "barber.user", "items", "items.service"})
    List<Appointment> findAll();

    // Una cita por id
    @Override
    @EntityGraph(attributePaths = {"user", "barber", "barber.user", "items", "items.service"})
    Optional<Appointment> findById(Integer id);

    // Citas del cliente
    @EntityGraph(attributePaths = {"user", "barber", "barber.user", "items", "items.service"})
    List<Appointment> findByUserIdUser(Integer idUser);

    // Citas del barbero
    @EntityGraph(attributePaths = {"user", "barber", "barber.user", "items", "items.service"})
    List<Appointment> findByBarberIdBarber(Integer idBarber);

    // ¿El barbero ya tiene una cita a esa fecha y hora que NO esté en el estado dado (cancelled)?
    boolean existsByBarberIdBarberAndAppointmentDateAndAppointmentTimeAndAppointmentStatusNot(
            Integer idBarber, LocalDate date, LocalTime time, AppointmentStatus status
    );
}
