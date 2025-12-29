package org.example.analyticsservice.service;

import org.apache.kafka.common.serialization.Serdes;
import org.apache.kafka.streams.KeyValue;
import org.apache.kafka.streams.kstream.Grouped;
import org.apache.kafka.streams.kstream.KStream;
import org.apache.kafka.streams.kstream.Materialized;
import org.apache.kafka.streams.kstream.TimeWindows;
import org.example.analyticsservice.dto.AnalyticsAggregate;
import org.example.analyticsservice.dto.OrderEvent;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.kafka.support.serializer.JsonSerde;

import java.time.Duration;
import java.util.function.Function;

@Configuration
public class AnalyticsService {

    @Bean
    public Function<KStream<String, OrderEvent>, KStream<String, AnalyticsAggregate>> analyticsFunction() {
        return (input) -> input
                .map((k, v) -> new KeyValue<>("GlobalStats", v))

                .groupByKey(Grouped.with(Serdes.String(), new JsonSerde<>(OrderEvent.class)))

                .windowedBy(TimeWindows.of(Duration.ofSeconds(5)))

                .aggregate(
                        () -> new AnalyticsAggregate(0L, 0.0),

                        (key, value, aggregate) -> {
                            aggregate.setCount(aggregate.getCount() + 1);
                            aggregate.setSumAmount(aggregate.getSumAmount() + value.getTotalAmount());
                            return aggregate;
                        },

                        Materialized.with(Serdes.String(), new JsonSerde<>(AnalyticsAggregate.class))
                )

                .toStream()

                .map((k, v) -> {
                    System.out.println("Fenêtre : " + k.window().startTime() + " - " + k.window().endTime());
                    System.out.println("Résultat : Commandes=" + v.getCount() + ", Total=" + v.getSumAmount());
                    return new KeyValue<>(k.window().startTime().toString(), v);
                });
    }
}