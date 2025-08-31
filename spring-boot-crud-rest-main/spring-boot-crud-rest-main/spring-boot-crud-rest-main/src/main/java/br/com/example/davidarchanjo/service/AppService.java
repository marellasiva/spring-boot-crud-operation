package br.com.example.davidarchanjo.service;

import br.com.example.davidarchanjo.model.dto.AppDTO;
import java.util.List;
import java.util.Optional;

public interface AppService {
    Long createNewApp(AppDTO dto);
    List<Optional<AppDTO>> getAllApps();
    Optional<AppDTO> getAppById(Long id);
    Optional<AppDTO> updateApp(Long id, AppDTO dto);
    void deleteAppById(Long id);
    void populate();
}
