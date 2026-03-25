package com.sanchitjain.journalApp.entity;

import com.sanchitjain.journalApp.enums.Sentiment;
import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.bson.types.ObjectId;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Date;

@Document(collection ="journal_entries")

//what does document do -> iit tells that this class is mapped with mongodb.
// to yeh journal_entries naam se ek collection bna dega or usse yeh entity map krdega
// Instance of this class will be equal to one document(means row)
@Data //this annotation consist of getters and setters and all other methods as well, this comes from intalling lombok as a dependecy
// so we don''t need to defines all getters and setters. these all will create during compilation time
@NoArgsConstructor
public class JournalEntry {
    @Id //to make this id as primary key
    private ObjectId id;
    private String title;
    private String content;
    private LocalDateTime date;
    private Sentiment sentiment;

}
