package jar;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import jar.dto.D;

@RestController
@RequestMapping("/api")
public class Index {
    @GetMapping("/")
    public D getD(){
        return new D();
    }
}
