package com.example.asset.service;

import com.example.asset.dtos.AssetDto;
import com.example.asset.entities.Asset;
import com.example.asset.exception.AssetNotFoundException;
import com.example.asset.repository.AssetRepository;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class AssetServiceImpl implements AssetService {

    private final AssetRepository assetRepository;

    private final ModelMapper modelMapper;

    @Override
    public List<AssetDto> getAll() {
        var asset = assetRepository.findAll();
        return asset
                .stream()
                .map(asset1 -> modelMapper.map(asset1, AssetDto.class))
                .toList();
    }

    @Override
    public AssetDto getById(long id) {

        Asset asset = assetRepository
                .findById((int) id)
                .orElseThrow(()-> new AssetNotFoundException("Asset with ID "+id+" not exists"));

        return modelMapper.map(asset, AssetDto.class);
    }

    @Override
    public AssetDto addAsset(AssetDto assetDto) {
        Asset asset = modelMapper.map(assetDto, Asset.class);
        Asset saved = assetRepository.save(asset);
        return modelMapper.map(saved, AssetDto.class);

    }

    @Override
    public AssetDto updateAsset(long id, AssetDto assetDto) {
        if(!assetRepository.existsById((int) id)){
            throw new AssetNotFoundException("Asset with ID "+id+" not exists");
        }
        Asset asset = modelMapper.map(assetDto, Asset.class);
        asset.setId(id);
        Asset saved = assetRepository.save(asset);
        return modelMapper.map(saved, AssetDto.class);

    }

    @Override
    public String deleteAsset(long id) {

        if(!assetRepository.existsById((int) id)){
            throw new AssetNotFoundException("Asset with ID "+id+" not exists");
        }
        assetRepository.deleteById((int) id);
        return "Asset with ID "+id+" deleted successfully";
    }
}
