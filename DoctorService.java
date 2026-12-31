
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;
import java.util.HashMap;
import java.util.Map;

@Service
public class DoctorService {

    @Autowired
    private DoctorRepository doctorRepository;

    @Autowired
    private AppointmentRepository appointmentRepository;

    // Get available time slots for a doctor on a given date
    public List<String> getAvailableTimeSlots(
            Long doctorId, LocalDate date) {

        Doctor doctor = doctorRepository.findById(doctorId)
                .orElseThrow(() ->
                        new RuntimeException("Doctor not found"));

        List<String> availableSlots = doctor.getAvailableTimes()
                .stream()
                .map(LocalTime::toString)
                .toList();

        List<String> bookedSlots = appointmentRepository
                .findBookedSlotsByDoctorAndDate(doctorId, date);

        availableSlots.removeAll(bookedSlots);

        return availableSlots;
    }

    // Validate doctor login credentials
    public Map<String, Object> validateDoctorLogin(
            String email, String password) {

        Map<String, Object> response = new HashMap<>();

        Doctor doctor = doctorRepository.findByEmail(email)
                .orElse(null);

        if (doctor != null && doctor.getPassword().equals(password)) {
            response.put("success", true);
            response.put("message", "Doctor login successful");
            response.put("doctorId", doctor.getDoctorId());
        } else {
            response.put("success", false);
            response.put("message", "Invalid email or password");
        }

        return response;
    }
}
