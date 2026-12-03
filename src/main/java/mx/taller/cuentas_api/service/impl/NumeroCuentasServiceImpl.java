package mx.taller.cuentas_api.service.impl;

import mx.taller.cuentas_api.service.NumeroCuentasService;

import java.util.concurrent.atomic.AtomicLong;

import org.springframework.stereotype.Service;

@Service
public class NumeroCuentasServiceImpl implements NumeroCuentasService {
    private final AtomicLong contador = new AtomicLong(1_000_000_000L);
    
    public String siguiente(){
        return Long.toString(contador.getAndIncrement());
    }

    
}
