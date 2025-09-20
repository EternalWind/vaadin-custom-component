package com.example.base.ui.component;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.IntStream;

import com.vaadin.flow.component.AbstractField;
import com.vaadin.flow.component.Tag;
import com.vaadin.flow.component.dependency.JsModule;
import com.vaadin.flow.component.dependency.NpmPackage;
import com.vaadin.flow.internal.JsonUtils;

@NpmPackage(value = "react-multi-date-picker", version = "4.5.2")
@JsModule("./reactmultidatepicker-connector.tsx")
@Tag("multi-date-picker")
public class MultiDatePicker extends AbstractField<MultiDatePicker, List<String>> {

    public MultiDatePicker() {
        super(List.of());

        getElement().executeJs("window.reactmultidatepickerConnectorInit($0, $1)", getElement(), JsonUtils.listToJson(getValue()));
        getElement().addEventListener("value-changed", e -> {
            final var jsonArray = e.getEventData().getArray("event.value");
            final var newValue = new ArrayList<String>(jsonArray.length());
            IntStream.range(0, jsonArray.length()).forEach(i -> newValue.add(jsonArray.getString(i)));

            setModelValue(newValue, true);
        })
        .addEventData("event.value")
        .debounce(1000);
    }

    @Override
    protected void setPresentationValue(List<String> newPresentationValue) {
        getElement().executeJs("this._c.setValue($0)", JsonUtils.listToJson(newPresentationValue));
    }
}
