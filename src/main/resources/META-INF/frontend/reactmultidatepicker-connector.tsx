import React, { useState } from "react";
import { Container, createRoot } from 'react-dom/client';
import DateObject from "react-date-object";
import DatePicker from "react-multi-date-picker";

declare global {
    interface Window {
        reactmultidatepickerConnectorInit: (element: any, initialValue: any) => void;
    }
}

declare global {
    interface Event {
        value: any;
    }
}

window.reactmultidatepickerConnectorInit = (element: any, initialValue: string[]) => {
    const root = createRoot(element);

    const Wrapper = () => {
        const [value, setValue] = useState(initialValue);

        const handleChange = (dates: DateObject[]) => {
            const formattedDates = dates.map(date => date.format("YYYY-MM-DD"));

            setValue(formattedDates);
            const event = new Event('value-changed');
            event.value = formattedDates;
            element.dispatchEvent(event);
        };

        element._c = {};
        element._c.setValue = (newValue: string[]) => setValue(newValue);

        return <DatePicker value={value} onChange={handleChange} />;
    };

    root.render(<Wrapper />);
}