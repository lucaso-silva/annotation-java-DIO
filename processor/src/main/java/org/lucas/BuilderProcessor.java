package org.lucas;

import com.google.auto.service.AutoService;
import com.squareup.javapoet.JavaFile;

import javax.annotation.processing.*;
import javax.lang.model.element.Element;
import javax.lang.model.element.TypeElement;
import javax.lang.model.type.TypeMirror;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.Map;
import java.util.Set;

import static java.util.stream.Collectors.toMap;
import static javax.lang.model.SourceVersion.*;
import static javax.lang.model.element.ElementKind.FIELD;

//We need to identify which annotation it will track (we need to identify which package or which annotation specifically)
@SupportedAnnotationTypes("org.lucas.Builder")
//We also need to specify which Java version
@SupportedSourceVersion(RELEASE_21)
//Lib do google
@AutoService(Processor.class)
public class BuilderProcessor extends AbstractProcessor {

    @Override
    public boolean process(final Set<? extends TypeElement> annotations, final RoundEnvironment roundEnv) {
        //Through the first loop we'll get all the annotations that our processor works (in this case it'll be only one: Builder)
        for(var annotation : annotations) {
            for(var element : roundEnv.getElementsAnnotatedWith(annotation)) {
                Map<String, TypeMirror> fields = element.getEnclosedElements().stream()
                        .filter(e -> e.getKind() == FIELD)
                        .collect(toMap(e -> e.getSimpleName().toString(), Element::asType));
                var packageName = processingEnv.getElementUtils().getPackageOf(element).toString();
                var className = element.getSimpleName().toString();
                var builderName = className + "Builder";

                var typeSpec = new BuilderGenerator().create(packageName, className, builderName, fields);
                var javaFile = JavaFile.builder(packageName, typeSpec)
                        .indent("    ")
                        .build();
                try(
                        var out = new PrintWriter(processingEnv.getFiler()
                                .createSourceFile(builderName)
                                .openWriter())
                ){
                    out.write(javaFile.toString());
                }catch(IOException e){
                    throw new RuntimeException(e);
                }
            }
        }
        return true;
    }
}
