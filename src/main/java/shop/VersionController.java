package shop;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

/** Which commit answers? The image carries it in the variable APP_COMMIT. */
@RestController
public class VersionController {

    record Version(String commit) {}

    private final String commit;

    VersionController(@Value("${APP_COMMIT:unknown}") String commit) {
        this.commit = commit;
    }

    @GetMapping("/version")
    Version version() {
        return new Version(commit);
    }
}
