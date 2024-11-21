package apap.tutorial.manpromanpro.restcontroller;

import java.util.Date;
import java.util.HashMap;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import apap.tutorial.manpromanpro.model.UserModel;
import apap.tutorial.manpromanpro.restdto.request.CreateUserRequestDTO;
import apap.tutorial.manpromanpro.restdto.response.BaseResponseDTO;
import apap.tutorial.manpromanpro.restdto.response.CreateUserResponseDTO;
import apap.tutorial.manpromanpro.restservice.UserRestService;
import apap.tutorial.manpromanpro.security.jwt.JwtUtils;

import org.springframework.web.bind.annotation.PostMapping;


@RestController
@RequestMapping("/api/auth")
public class AuthRestController {
    @Autowired
    UserRestService userService;

    @Autowired
    private JwtUtils jwtUtils;

    @Autowired
    private BCryptPasswordEncoder passwordEncoder;

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody UserModel userLogin) {
        var baseResponseDTO = new BaseResponseDTO<>();

        try {
            // Validasi username
            UserModel user = userService.findByUsername(userLogin.getUsername());
            if (user == null || !passwordEncoder.matches(userLogin.getPassword(), user.getPassword())) {
                // Response jika username atau password salah
                baseResponseDTO.setStatus(HttpStatus.UNAUTHORIZED.value());
                baseResponseDTO.setMessage("Username atau Password salah!");
                baseResponseDTO.setTimestamp(new Date());
                baseResponseDTO.setData(null);

                return new ResponseEntity<>(baseResponseDTO, HttpStatus.UNAUTHORIZED);
            }

             // Generate token jika login berhasil
            String token = jwtUtils.generateJwtToken(user.getUsername());
            Map<String, String> data = new HashMap<>();
            data.put("token", token);

            // Response jika login berhasil
            baseResponseDTO.setStatus(HttpStatus.OK.value());
            baseResponseDTO.setMessage("Login berhasil!");
            baseResponseDTO.setTimestamp(new Date());
            baseResponseDTO.setData(data);

            return new ResponseEntity<>(baseResponseDTO, HttpStatus.OK);

        } catch (Exception e) {
            // Response jika terjadi error
            baseResponseDTO.setStatus(HttpStatus.INTERNAL_SERVER_ERROR.value());
            baseResponseDTO.setMessage("Terjadi kesalahan pada server.");
            baseResponseDTO.setTimestamp(new Date());
            baseResponseDTO.setData(null);

            return new ResponseEntity<>(baseResponseDTO, HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
}
