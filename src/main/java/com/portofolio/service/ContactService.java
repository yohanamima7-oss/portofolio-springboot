package com.portofolio.service;

import com.portofolio.model.ContactMessage;
import org.springframework.stereotype.Service;

import java.util.List;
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
}
