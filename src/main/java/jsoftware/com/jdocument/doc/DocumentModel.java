/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package jsoftware.com.jdocument.doc;

import java.io.File;

/**
 *
 * @author juanp
 */
public interface DocumentModel<T> {

    public DocumentModel open();

    public DocumentModel addAtributte(String key, String value);

    public DocumentModel setTemplate(String url);

    public DocumentModel setTemplate(File url);
    
    public T build();
    
    
}
