package barbershop.controller;

import barbershop.model.Appointment;
import barbershop.repository.AppointmentRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/appointments")
@CrossOrigin(origins = "*")
public class AppointmentController {

    @Autowired
    private AppointmentRepository appointmentRepository;

    @PostMapping
public Object createAppointment(@RequestBody Appointment appointment) {

    boolean exists =
    appointmentRepository.existsByDateAndTime(
        appointment.getDate(),
        appointment.getTime()
    );

    if(exists){
        return "This time slot is already booked!";
    }

    return appointmentRepository.save(appointment);
}

    @GetMapping
    public List<Appointment> getAllAppointments() {
        return appointmentRepository.findAll();
    }

    @DeleteMapping("/{id}")
    public void deleteAppointment(@PathVariable Long id) {
        appointmentRepository.deleteById(id);
    }

    @PutMapping("/{id}/status")
public Appointment updateStatus(@PathVariable Long id, @RequestBody Appointment updatedAppointment) {
    Appointment appointment = appointmentRepository.findById(id).orElseThrow();

    appointment.setStatus(updatedAppointment.getStatus());

    return appointmentRepository.save(appointment);
}
}