package re.edu.hackathon.service;

import org.springframework.data.domain.Page;
import re.edu.hackathon.dto.request.LogisticRequestDto;
import re.edu.hackathon.dto.response.LogisticResponseDto;

public interface LogisticService {

    LogisticResponseDto create(LogisticRequestDto dto);

    Page<LogisticResponseDto> getAllLogistics(
            int page, int size
    );

    LogisticResponseDto update(LogisticRequestDto dto);

    LogisticResponseDto patch(LogisticRequestDto dto);

    LogisticResponseDto delete(Long id);

}
