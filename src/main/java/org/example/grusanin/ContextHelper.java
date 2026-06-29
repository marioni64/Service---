package org.example.grusanin;

import lombok.RequiredArgsConstructor;
import org.springframework.context.ApplicationContext;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class ContextHelper {

    private final ApplicationContext applicationContext;
}
