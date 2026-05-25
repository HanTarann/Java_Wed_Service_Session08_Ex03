package ra.edu.aspect;

import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import org.aspectj.lang.annotation.*;
import org.springframework.stereotype.Component;
import ra.edu.annotation.RequireManagerApproval;

@Aspect
@Component
@RequiredArgsConstructor
public class ManagerApprovalAspect {
    private final HttpServletRequest request;

    @Before("""
            @annotation(requireManagerApproval)
            """)
    public void checkManagerRole(RequireManagerApproval requireManagerApproval) {
        String role = request.getHeader("X-Role");

        if (role == null || !role.equalsIgnoreCase("MANAGER")) {
            throw new SecurityException(
                    "Chỉ MANAGER mới được refund"
            );
        }
    }
}