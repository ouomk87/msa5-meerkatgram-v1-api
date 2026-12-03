package com.meerkatgram.v1.domain.post.service;

import com.meerkatgram.v1.domain.post.entity.Post;
import com.meerkatgram.v1.domain.post.mapper.PostMapper;
import com.meerkatgram.v1.domain.post.request.PostIndexRequestDTO;
import com.meerkatgram.v1.domain.post.response.PostPaginationResponseDTO;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class PostService {
    private final PostMapper postMapper;

    // public PostService(PostMapper postMapper){
    //     this.postMapper = postMapper;
    // }

    public PostPaginationResponseDTO getPagination(PostIndexRequestDTO postIndexRequestDTO){
        int page = postIndexRequestDTO.page();
        int limit = postIndexRequestDTO.limit();
        //page가 `0`일 경우 1 페이지 반환
        //int offset = postIndexRequestDTO.page() * postIndexRequestDTO.limit();
        int offset = page * limit;

        //다음페이지 여부 확인 하기 위해 `limit + 1` 해서 조회
        //조회 결과의 갯수가 limit보다 클 경우, 다음 페이지 정보가 있다.
        List<Post> pagination = postMapper.pagination(offset, limit + 1);
        boolean hasNext = pagination.size() > limit;

        // int nextOffset = (page + 1) * limit;
        // List<Post> nextPagination= postMapper.pagination(nextOffset, limit);
        // 이렇게 하면 효율이 안 좋음

        PostPaginationResponseDTO postPaginationResponseDTO = new PostPaginationResponseDTO(pagination, page, hasNext);


        return postPaginationResponseDTO;

        //return String.format("서비스:%d", page);

    }
}
