```java
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.time.LocalDate;
import java.util.HashMap;
import java.util.Map;
import java.util.List;

@RestController
@RequestMapping("/api/doctors")
public class DoctorController {

    @Autowired
    private DoctorService doctorService;

    @Autowired
    private TokenService tokenService;

    @GetMapping("/availability")
    public ResponseEntity<?> getDoctorAvailability(
            @RequestHeader("Authorization") String token,
            @RequestParam Long doctorId,
            @RequestParam String date) {

        Map<String, Object> response = new HashMap<>();

        try {
            if (token == null || !token.startsWith("Bearer ")) {
                response.put("success", false);
                response.put("message", "Invalid or missing token");
                return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(response);
            }

            String jwtToken = token.substring(7);

            if (!tokenService.validateToken(jwtToken)) {
                response.put("success", false);
                response.put("message", "Invalid or expired token");
                return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(response);
            }

            LocalDate appointmentDate = LocalDate.parse(date);

            List<String> availableSlots =
                    doctorService.getAvailableTimeSlots(doctorId, appointmentDate);

            response.put("success", true);
            response.put("message", "Doctor availability retrieved successfully");
            response.put("doctorId", doctorId);
            response.put("date", date);
            response.put("availableSlots", availableSlots);

            return ResponseEntity.ok(response);

        } catch (Exception e) {
            response.put("success", false);
            response.put("message", "Unable to retrieve doctor availability");
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(response);
        }
    }
}
```
