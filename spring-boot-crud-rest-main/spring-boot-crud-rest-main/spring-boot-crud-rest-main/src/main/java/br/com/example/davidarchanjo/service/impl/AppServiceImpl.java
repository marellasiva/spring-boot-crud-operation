package br.com.example.davidarchanjo.service.impl;

import br.com.example.davidarchanjo.model.domain.App;
import br.com.example.davidarchanjo.model.dto.AppDTO;
import br.com.example.davidarchanjo.builder.AppBuilder;
import br.com.example.davidarchanjo.repository.AppRepository;
import br.com.example.davidarchanjo.service.AppService;

import com.github.javafaker.Faker;

import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

@Service
public class AppServiceImpl implements AppService {

    private final AppRepository appRepository;
    private final AppBuilder appBuilder;
    private final Faker faker = new Faker();

    // Manual constructor - no Lombok
    public AppServiceImpl(AppRepository appRepository, AppBuilder appBuilder) {
        this.appRepository = appRepository;
        this.appBuilder = appBuilder;
    }

    @Override
    public Long createNewApp(AppDTO dto) {
        App app = appBuilder.build(dto);
        App saved = appRepository.save(app);
        return saved.getId();
    }

    @Override
    public List<Optional<AppDTO>> getAllApps() {
        return appRepository.findAll()
                .stream()
                .map(appBuilder::build)
                .collect(Collectors.toList());
    }

    @Override
    public Optional<AppDTO> getAppById(Long id) {
        return appRepository.findById(id)
                .flatMap(appBuilder::build);
    }

    @Override
    public Optional<AppDTO> updateApp(Long id, AppDTO dto) {
        return appRepository.findById(id)
                .map(app -> appBuilder.build(dto, app))
                .map(appRepository::save)
                .flatMap(appBuilder::build);
    }

    @Override
    public void deleteAppById(Long id) {
        appRepository.deleteById(id);
    }

    @Override
    public void populate() {
        IntStream.range(0, 100).forEach(i -> {
            App app = App.builder()
                    .author(faker.book().author())
                    .name(faker.app().name())
                    .version(faker.app().version())
                    .build();
            appRepository.save(app);
        });
    }
}
