package co.istad.hom.elearning.features.auth;

import co.istad.hom.elearning.features.auth.dto.RegisterRequest;
import co.istad.hom.elearning.features.auth.dto.RegisterResponse;

public interface AuthService {

    RegisterResponse register(RegisterRequest registerRequest);

}
