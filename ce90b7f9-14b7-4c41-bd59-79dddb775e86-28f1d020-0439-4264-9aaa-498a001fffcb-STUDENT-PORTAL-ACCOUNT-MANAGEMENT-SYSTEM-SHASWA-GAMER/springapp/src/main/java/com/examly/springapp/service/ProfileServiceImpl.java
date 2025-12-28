package com.examly.springapp.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.examly.springapp.model.Profile;
import com.examly.springapp.repository.ProfileRepo;

@Service
public class ProfileServiceImpl implements ProfileService {

    private final ProfileRepo repo;
    
    public ProfileServiceImpl(ProfileRepo repo) {
        this.repo = repo;
    }
    
    public Profile createProfile(Profile profile) {
        return repo.save(profile);
    }

    public List<Profile> getAllProfiles() {
        return repo.findAll();
    }
    
    public Profile getProfileById(Long id) {
        Optional<Profile> profile = repo.findById(id);
        if (profile.isEmpty()) {
            throw new RuntimeException("Profile not found");
        }
        return profile.get();
    }
    
    public Profile updateProfile(Long id, Profile profile) {
        if (repo.existsById(id)) {
            profile.setProfileId(id);
            return repo.save(profile);
        }
        throw new RuntimeException("Profile not found");
    }
    
    public boolean deleteProfile(Long id) {
        if (repo.existsById(id)) {
            repo.deleteById(id);
            return true;
        }
        return false;
    }
    
    public List<Profile> getProfilesByFirstName(String firstName) {
        return repo.findByFirstName(firstName);
    }
    
    public List<Profile> getProfilesByFirstNameAndAddress(String firstName, String address) {
        return repo.findByFirstNameAndAddress(firstName, address);
    }
}
