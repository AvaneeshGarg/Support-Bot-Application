package com.avaneesh.support_bot.utils;

import java.io.IOException;
import java.util.List;

import org.springframework.context.annotation.Configuration;

import com.google.common.base.Optional;
import com.optimaize.langdetect.LanguageDetector;
import com.optimaize.langdetect.LanguageDetectorBuilder;
import com.optimaize.langdetect.i18n.LdLocale;
import com.optimaize.langdetect.ngram.NgramExtractors;
import com.optimaize.langdetect.profiles.LanguageProfile;
import com.optimaize.langdetect.profiles.LanguageProfileReader;

@Configuration
public class LanguageDetectionUtil {

    private static final LanguageDetector detector;

    static {
        try {
            List<LanguageProfile> profiles = new LanguageProfileReader().readAllBuiltIn();
            detector = LanguageDetectorBuilder.create(NgramExtractors.standard())
                    .withProfiles(profiles)
                    .build();
        } catch (IOException e) {
            throw new RuntimeException("Failed to load language profiles", e);
        }
    }

    public String detect(String text) {
        Optional<LdLocale> lang = detector.detect(text);
        return lang.isPresent() ? lang.get().getLanguage() : "unknown";
    }
}
