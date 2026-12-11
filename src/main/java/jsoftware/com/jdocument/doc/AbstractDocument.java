/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package jsoftware.com.jdocument.doc;

import java.io.File;
import java.util.Map;
import jsoftware.com.jblue.util.Func;

/**
 *
 * @author juanp
 */
public class AbstractDocument<T> implements DocumentModel<T> {

    private String url;
    private File file;
    Map<String, String> map;

    @Override
    public DocumentModel open() {
        if (Func.isNullEmptyBlank(url)) {
            throw new NullPointerException("LA URL NO PUEDE SER NULL");
        }
        if (Func.isNull(file)) {
            file = new File(url);
        }
        if (Func.isNull(file)) {
            throw new NullPointerException("EL ARCHIVO NO PUEDE SER NULL");
        }
        return this;
    }

    @Override
    public DocumentModel addAtributte(String key, String value) {
        if (Func.isNullEmptyBlank(key) || Func.isNullEmptyBlank(value)) {
            throw new NullPointerException("LA CLAVE O EL VALOR NO PUEDE SER NULL");
        }
        map.putIfAbsent(key, value);
        return this;
    }

    @Override
    public DocumentModel setTemplate(String url) {
        this.url = url;
        return this;
    }

    @Override
    public DocumentModel setTemplate(File file) {
        this.file = file;
        return this;
    }

    @Override
    public T build() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

}
