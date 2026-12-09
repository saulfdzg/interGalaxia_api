package com.joyfe.interGalaxia_api.repository;

import com.joyfe.interGalaxia_api.model.Gallery;
import com.joyfe.interGalaxia_api.model.MediaType;
import org.springframework.stereotype.Repository;

import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

@Repository
public class InMemoryGalleryRepository implements GalleryRepository {

    private final Map<Long, Gallery> items = new ConcurrentHashMap<>();
    private final AtomicLong sequence = new AtomicLong(0);

    @Override
    public Gallery save(Gallery item) {
        items.put(item.getId(), item);
        sequence.accumulateAndGet(item.getId(), Math::max);
        return item;
    }

    @Override
    public Optional<Gallery> findById(Long id) {
        return Optional.ofNullable(items.get(id));
    }

    @Override
    public List<Gallery> findAll() {
        return items.values().stream()
                .sorted(Comparator.comparingLong(Gallery::getId))
                .toList();
    }

    @Override
    public boolean deleteById(Long id) {
        return items.remove(id) != null;
    }

    @Override
    public int count() {
        return items.size();
    }

    @Override
    public List<Gallery> findByType(MediaType type) {
        return findAll().stream()
                .filter(item -> item.getType() == type)
                .toList();
    }

    @Override
    public Long nextId() {
        return sequence.incrementAndGet();
    }
}
