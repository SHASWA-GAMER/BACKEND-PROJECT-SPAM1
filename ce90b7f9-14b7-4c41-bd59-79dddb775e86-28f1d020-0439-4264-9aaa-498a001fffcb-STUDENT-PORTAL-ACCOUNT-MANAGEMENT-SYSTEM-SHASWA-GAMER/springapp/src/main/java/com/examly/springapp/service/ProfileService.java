package com.examly.springapp.service;

import java.util.List;

import com.examly.springapp.model.Profile;

public interface ProfileService {
    Profile createProfile(Profile profile);
    List<Profile> getAllProfiles();
    Profile getProfileById(Long id);
    Profile updateProfile(Long id, Profile profile);
    boolean deleteProfile(Long id);
    List<Profile> getProfilesByFirstName(String firstName);
    List<Profile> getProfilesByFirstNameAndAddress(String firstName, String address);
}
