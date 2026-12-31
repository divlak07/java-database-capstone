
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import jakarta.validation.Valid;
import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/prescriptions")
public class PrescriptionController {

    @Autowired
    private PrescriptionService prescriptionService;

    @Autowired
    private TokenService tokenService;

    @PostMapping
    public ResponseEntity<?> savePrescription(
            @RequestHeader(value = "Authorization", required = false) String token,
            @Valid @RequestBody Prescription prescription) {

        Map<String, Object> response = new HashMap<>();

        try {
            if (token == null || !token.startsWith("Bearer ")) {
                response.put("success", false);
                response.put("message", "Authorization token is missing");
                return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(response);
            }

            String jwtToken = token.substring(7);

            if (!tokenService.validateToken(jwtToken)) {
                response.put("success", false);
                response.put("message", "Invalid or expired token");
                return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(response);
            }

            Prescription savedPrescription =
                    prescriptionService.savePrescription(prescription);

            response.put("success", true);
            response.put("message", "Prescription saved successfully");
            response.put("data", savedPrescription);

            return ResponseEntity.status(HttpStatus.CREATED).body(response);

        } catch (Exception e) {
            response.put("success", false);
            response.put("message", "Unable to save prescription");

            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(response);
        }
    }
}
