package com.example.profile_service.service;

import com.example.profile_service.model.Profile;
import com.example.profile_service.repository.ProfileRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

@Slf4j
@Service
@RequiredArgsConstructor
public class ProfileService {

    private final ProfileRepository profileRepository;

    @Transactional(readOnly = true)
    public List<Profile> getAllProfiles() {
        log.debug("All profiles are fetched");
        return profileRepository.findAll();
    }

    @Transactional(readOnly = true)
    public Profile getProfileById(Long id) {
        return profileRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Profile not found, id: " + id));
    }

    @Transactional
    public Profile createProfile(Profile profile) {
        if (profileRepository.existsByEmail(profile.getEmail())) {
            throw new RuntimeException(
                    "This email already exist: " + profile.getEmail());
        }
        Profile saved = profileRepository.save(profile);
        log.debug("New profil created, id: {}", saved.getId());
        return saved;
    }

    @Transactional
    public Profile updateProfile(Long id, Profile updated) {
        Profile existing = getProfileById(id);
        existing.setName(updated.getName());
        existing.setEmail(updated.getEmail());
        existing.setBio(updated.getBio());
        return profileRepository.save(existing);
    }

    @Transactional
    public void deleteProfile(Long id) {
        getProfileById(id);
        profileRepository.deleteById(id);
        log.debug("Profil deleted, id: {}", id);
    }
}