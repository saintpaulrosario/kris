//package com.saint.kris.service;
//
//import com.saint.kris.dao.TextDao;
//import com.saint.kris.entity.Text;
//import com.saint.kris.entity.TranslationText;
//import com.saint.kris.repository.TextRepository;
//import org.junit.jupiter.api.BeforeEach;
//import org.junit.jupiter.api.Test;
//import org.mockito.InjectMocks;
//import org.mockito.Mock;
//import org.mockito.Mockito;
//import org.mockito.MockitoAnnotations;
//
//import java.util.Optional;
//import java.util.UUID;
//
//import static org.junit.jupiter.api.Assertions.*;
//
//class TextFacadeTest {
//
//    @Mock
//    private TextFacade<Text, TextDao> subject;
//
//    @InjectMocks
//    private TextRepository repository;
//
//    TranslationText entity;
//
////    @BeforeEach
////    void setUp() {
////        subject = new TextService(repository);
////        TranslationText.builder()
////                .id(UUID.randomUUID())
////                .ordinal(1)
////                        .build();
////        Mockito.when(repository.findBySku(Mockito.any(UUID.class))).thenReturn(Optional.ofNullable(entity));
////
////        MockitoAnnotations.openMocks(repository);
////        MockitoAnnotations.openMocks(subject);
////    }
//
//    @Test
//    public  void fetchTest(){
//        Optional<TextDao> dao =  subject.fetch(UUID.randomUUID());
//        assertEquals(dao,entity);
//    }
//}