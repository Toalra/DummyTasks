package test.models.requests;

public record UserAuthCredsReq(
        String username,
        String password
) {
}
