package com.portofolio.service;

import com.portofolio.model.ContactMessage;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicLong;

@Service
public class ContactService {

    private final List<ContactMessage> messages = new CopyOnWriteArrayList<>();
    private final AtomicLong counter = new AtomicLong();

    public ContactMessage save(ContactMessage m) {
        ContactMessage baru = new ContactMessage(counter.incrementAndGet(), m.nama(), m.email(), m.pesan());
        messages.add(baru);
        return baru;
    }

    public List<ContactMessage> findAll() { return List.copyOf(messages); }

    public Optional<ContactMessage> findById(Long id) {
        return messages.stream().filter(m -> id.equals(m.id())).findFirst();
    }

    public Optional<ContactMessage> update(Long id, ContactMessage m) {
        for (int i = 0; i < messages.size(); i++) {
            if (id.equals(messages.get(i).id())) {
                ContactMessage baru = new ContactMessage(id, m.nama(), m.email(), m.pesan());
                messages.set(i, baru);
                return Optional.of(baru);
            }
        }
        return Optional.empty();
    }

    public boolean delete(Long id) {
        return messages.removeIf(m -> id.equals(m.id()));
    }
}