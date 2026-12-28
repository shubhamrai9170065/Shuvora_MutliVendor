package com.shuvora.service.impl;

import com.shuvora.entity.HomeCategory;
import com.shuvora.exceptions.HomeCategoryException;
import com.shuvora.mapper.HomeCategoryMapper;
import com.shuvora.repository.HomeCategoryRepository;
import com.shuvora.request.CreateHomeCategoryRequest;
import com.shuvora.request.UpdateHomeCategoryRequest;
import com.shuvora.service.HomeCategoryService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class HomeCategroyServiceImpl implements HomeCategoryService {

    private final HomeCategoryRepository homeCategoryRepository;

    @Override
    public HomeCategory createHomeCategory(CreateHomeCategoryRequest  createHomeCategoryRequest) {
        return homeCategoryRepository.save(HomeCategoryMapper.homeCategoryRequestToHomeCategory(createHomeCategoryRequest));
    }

    @Override
    public List<HomeCategory> createCategories(List<CreateHomeCategoryRequest> homeCategoryReqests) {
        List<HomeCategory> homeCategories = homeCategoryRepository.findAll();
        if(homeCategories.isEmpty()){
            homeCategories = homeCategoryReqests.stream().map(HomeCategoryMapper::homeCategoryRequestToHomeCategory).collect(Collectors.toList());
            return homeCategoryRepository.saveAll(homeCategories);
        }
        return homeCategoryRepository.findAll();
    }

    @Override
    public HomeCategory updateHomeCategory(UpdateHomeCategoryRequest updateHomeCategoryRequest, Long id) throws HomeCategoryException {
        HomeCategory existingHomeCategory = homeCategoryRepository.findById(id).
                            orElseThrow(() -> new HomeCategoryException("Home Category not found for id: " + id));

        if(updateHomeCategoryRequest.getName() != null){
            existingHomeCategory.setName(updateHomeCategoryRequest.getName());
        }
        if(updateHomeCategoryRequest.getCategory() != null){
            existingHomeCategory.setCategory(updateHomeCategoryRequest.getCategory());
        }

        if(updateHomeCategoryRequest.getImage() != null){
            existingHomeCategory.setImage(updateHomeCategoryRequest.getImage());
        }
        if(updateHomeCategoryRequest.getSection() != null){
            existingHomeCategory.setSection(updateHomeCategoryRequest.getSection());
        }
        return homeCategoryRepository.save(existingHomeCategory);
    }

    @Override
    public List<HomeCategory> getAllHomeCategories() {
        return homeCategoryRepository.findAll();
    }
}
