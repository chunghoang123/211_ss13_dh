package re.edu.hackathon.service;

import org.springframework.data.domain.Page;
import org.springframework.stereotype.Service;
import re.edu.hackathon.dto.request.LogisticRequestDto;
import re.edu.hackathon.dto.response.LogisticResponseDto;
import re.edu.hackathon.entity.Logistic;
import re.edu.hackathon.repository.LogisticRepository;

@Service

public class LogisticServiceImpl implements LogisticService{
    private final LogisticRepository logisticRepository;

    public LogisticServiceImpl(LogisticRepository logisticRepository) {
        this.logisticRepository = logisticRepository;
    }

    @Override
    public LogisticResponseDto create(LogisticRequestDto dto) {
        Logistic logistic = Logistic.builder()
                .ten(dto.getTen())
                .gia(dto.getGia())
                .sku(dto.getSku())
                .loai(dto.getLoai())
                .build();

        logisticRepository.save(logistic);
        return LogisticRequestDto.builder()
                .ma(logistic.getMa())
                .ten(logistic.getTen())
                .gia(logistic.getGia())
                .sku(logistic.getSku())
                .loai(logistic.getLoai())
                .build();

    }

    @Override
    public Page<LogisticResponseDto> getAllLogistics(int page, int size) {
        return null;
    }

    @Override
    public LogisticResponseDto update(LogisticRequestDto dto) {
        return null;
    }

    @Override
    public LogisticResponseDto patch(LogisticRequestDto dto) {
        return null;
    }

    @Override
    public LogisticResponseDto delete(Long id) {
        return null;
    }
}
