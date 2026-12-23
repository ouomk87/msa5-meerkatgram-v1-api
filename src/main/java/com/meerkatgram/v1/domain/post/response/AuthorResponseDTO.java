package com.meerkatgram.v1.domain.post.response;

import com.meerkatgram.v1.domain.post.entity.Author;
import com.meerkatgram.v1.domain.user.entity.User;

public record AuthorResponseDTO(
    Long id,
    String nickname,
    String profile
) {
    //팩토리 메소드
    public static AuthorResponseDTO from(Author author){
        // `author`가 NULL일 경우, 참조에러가 발생할 수 있으므로, 사전에 NULL 체크를 한다.
        if(author == null){
            return  null;
        }
        return new AuthorResponseDTO(author.getId(), author.getNickname(), author.getProfile());
    }

    public static void from(User user, String accessToken, String refreshToken) {
        
    }
}
