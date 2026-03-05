package ch.supsi.os.frontend.model.impl;

import ch.supsi.os.frontend.model.api.IEvent;
import ch.supsi.os.frontend.model.api.IEventDispatcher;
import ch.supsi.os.frontend.model.api.IEventListener;
import ch.supsi.os.frontend.model.impl.command.*;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.google.inject.Inject;
import com.google.inject.Injector;
import com.google.inject.Singleton;

import java.util.ArrayList;
import java.util.List;

/**
 * Implementation of the {@link IEventDispatcher} interface for managing and dispatching events.
 *
 * <p>This class registers a set of predefined {@link IEventListener} instances corresponding to various commands
 * and dispatches events to all registered listeners. It ensures that each listener has the opportunity to handle
 * the dispatched event.</p>
 *
 * <p>Authors: Pierpaolo Casati, Luca Del Curto, Mattia Christen</p>
 */
@Singleton
public class EventDispatcher implements IEventDispatcher {

    private final List<IEventListener> listeners;
    private final Injector injector;

    /**
     * Constructs an {@code EventDispatcher} with a {@link Injector} for dependency injection.
     *
     * <p>This constructor initializes the list of event listeners with predefined command instances
     * such as {@link OpenImageCommand}, {@link ExecutePipelineCommand}, and others.</p>
     *
     * @param injector the Guice {@link Injector} used to instantiate command listeners.
     */
    @Inject
    public EventDispatcher(Injector injector) {
        this.injector = injector;
        this.listeners = new ArrayList<>();
        registerListener(injector.getInstance(OpenImageCommand.class));
        registerListener(injector.getInstance(ExecutePipelineCommand.class));
        registerListener(injector.getInstance(ClearPipelineCommand.class));
        registerListener(injector.getInstance(AddTransformationCommand.class));
        registerListener(injector.getInstance(ChangeLanguageCommand.class));
        registerListener(injector.getInstance(OpenAboutCommand.class));
        registerListener(injector.getInstance(SaveAsImageCommand.class));
        registerListener(injector.getInstance(SaveImageCommand.class));
        registerListener(injector.getInstance(ExitCommand.class));
        registerListener(injector.getInstance(ClearHistoryCommand.class));
    }

    /**
     * Registers a new {@link IEventListener}.
     *
     * @param listener the event listener to register.
     */
    @Override
    public void registerListener(IEventListener listener) {
        listeners.add(listener);
    }

    /**
     * Dispatches an event to all registered listeners.
     *
     * <p>Each listener is given the opportunity to handle the event by invoking its
     * {@link IEventListener#tryToHandleEvent(IEvent)} method.</p>
     *
     * <p>Exceptions during event handling are caught and logged to {@code System.err}.</p>
     *
     * @param event the event to dispatch to all listeners.
     */
    @Override
    public void dispatchEvent(IEvent event) {
        for (IEventListener listener : listeners) {
            try {
                listener.tryToHandleEvent(event);
            } catch (JsonProcessingException e) {
                System.err.println(e.getMessage());
            }
        }
    }
}
