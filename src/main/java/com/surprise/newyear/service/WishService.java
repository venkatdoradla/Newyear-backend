package com.surprise.newyear.service;

import java.util.Map;
import org.springframework.stereotype.Service;


    @Service
    public class WishService {

        public Map<String, String> getWish() {

            return Map.of(

                    "message",
                    "Dear Bhavya, may this new year bring you "
                            + "endless happiness, success and beautiful memories. "
                            + "May your smile always shine. ❤️",

                    "secret",
                    "You are a very special person in my life. "
                            + "I wish you happiness today and always. 💖",

                    "from", "Ram ❤️"
            );
        }
    }

