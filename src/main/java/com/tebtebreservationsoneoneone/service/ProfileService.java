package com.tebtebreservationsoneoneone.service;

import java.util.List;
import java.util.Date;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.ResponseEntity;

import com.tebtebreservationsoneoneone.domain.Profile;
import com.tebtebreservationsoneoneone.dto.ProfileDTO;
import com.tebtebreservationsoneoneone.dto.ProfileSearchDTO;
import com.tebtebreservationsoneoneone.dto.ProfilePageDTO;
import com.tebtebreservationsoneoneone.dto.ProfileConvertCriteriaDTO;
import com.tebtebreservationsoneoneone.service.GenericService;
import com.tebtebreservationsoneoneone.dto.common.RequestDTO;
import com.tebtebreservationsoneoneone.dto.common.ResultDTO;
import java.util.List;
import java.util.Optional;





public interface ProfileService extends GenericService<Profile, Integer> {

	List<Profile> findAll();

	ResultDTO addProfile(ProfileDTO profileDTO, RequestDTO requestDTO);

	ResultDTO updateProfile(ProfileDTO profileDTO, RequestDTO requestDTO);

    Page<Profile> getAllProfiles(Pageable pageable);

    Page<Profile> getAllProfiles(Specification<Profile> spec, Pageable pageable);

	ResponseEntity<ProfilePageDTO> getProfiles(ProfileSearchDTO profileSearchDTO);
	
	List<ProfileDTO> convertProfilesToProfileDTOs(List<Profile> profiles, ProfileConvertCriteriaDTO convertCriteria);

	ProfileDTO getProfileDTOById(Integer profileId);



	
}
