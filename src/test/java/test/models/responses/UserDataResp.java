package test.models.responses;

public record UserDataResp(
        Integer id,
        String username,
        String email,
        String firstName,
        String lastName,
        String gender,
        String image,
        String accessToken,
        String refreshToken
) {
}
