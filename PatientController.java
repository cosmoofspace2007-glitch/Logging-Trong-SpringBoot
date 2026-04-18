import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/patients")
@Slf4j
public class PatientController
{
    @PostMapping
    public String addPatient(@RequestBody PatientDTO patient) {

        log.info("Received new patient: {}", patient.getName());

        if (patient.getAge() > 120) {
            log.warn("Suspicious age detected for patient {}: {}",
                    patient.getName(), patient.getAge());
        }

        return "Patient added successfully";
    }
}
