package ra.edu.aspect;

import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import org.aspectj.lang.annotation.*;
import org.springframework.stereotype.Component;
import ra.edu.annotation.RequireOtp;

@Aspect
@Component
@RequiredArgsConstructor
public class OtpAspect {
    private final HttpServletRequest request;

    @Before("@annotation(requireOtp)")
    public void checkOtp(
            RequireOtp requireOtp
    ) {

        String otp = request.getHeader("X-OTP");

        if (otp == null ||
                !otp.equals("123456")) {

            throw new SecurityException(
                    "OTP không hợp lệ"
            );
        }
    }
}