package br.com.example.davidarchanjo.builder;

import java.util.Optional;
import br.com.example.davidarchanjo.model.domain.App;
import br.com.example.davidarchanjo.model.dto.AppDTO;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Component;

@Component
public class AppBuilder {

    private final ModelMapper modelMapper;

    // Explicit constructor initializing ModelMapper
    public AppBuilder(ModelMapper modelMapper) {
        this.modelMapper = modelMapper;
    }

    public App build(AppDTO dto) {
        return modelMapper.map(dto, App.class);
    }

    public Optional<AppDTO> build(App domain) {
        return Optional.ofNullable(modelMapper.map(domain, AppDTO.class));
    }

    public App build(AppDTO dto, App domain) {
        modelMapper.map(dto, domain);
        return domain;
    }
}
