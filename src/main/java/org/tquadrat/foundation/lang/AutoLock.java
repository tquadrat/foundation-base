/*
 * ============================================================================
 * Copyright © 2002-2026 by Thomas Thrien.
 * All Rights Reserved.
 * ============================================================================
 *
 * Licensed to the public under the agreements of the GNU Lesser General Public
 * License, version 3.0 (the "License"). You may obtain a copy of the License at
 *
 *      http://www.gnu.org/licenses/lgpl.html
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS, WITHOUT
 * WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied. See the
 * License for the specific language governing permissions and limitations
 * under the License.
 */

package org.tquadrat.foundation.lang;

import static org.apiguardian.api.API.Status.DEPRECATED;
import static org.apiguardian.api.API.Status.STABLE;
import static org.tquadrat.foundation.lang.Objects.requireNonNullArgument;

import java.io.Serial;
import java.util.Optional;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.Lock;

import org.apiguardian.api.API;
import org.tquadrat.foundation.annotation.ClassVersion;
import org.tquadrat.foundation.exception.WrapperException;
import org.tquadrat.foundation.lang.internal.AutoLockImpl;

/**
 *  <p>{@summary A wrapper for locks that supports the
 *  {@code try-with-resources} feature of Java&nbsp;7.}</p>
 *  <p>Instead of</p>
 *  <div class="source-container"><pre>  m_Lock.lock();
 *  try
 *  {
 *      &hellip;
 *  }
 *  finally
 *  {
 *      m_Lock.unlock();
 *  }</pre></div>
 *  <p>you can write now</p>
 *  <div class="source-container"><pre>  private final AutoLock m_AutoLock = AutoLock.of();
 *
 *  &hellip;
 *
 *  try( final var ignored = m_AutoLock.lock() )
 *  {
 *      &hellip;
 *  }</pre></div>
 *  <p>The creation of the local reference to the wrapper object means some
 *  overhead but in very most scenarios this is negligible.</p>
 *  <p>{@code AutoLock} will expose the methods
 *  {@link #lock()}
 *  and
 *  {@link #lockInterruptibly()}
 *  of the interface
 *  {@link java.util.concurrent.locks.Lock Lock}
 *  with a return value of type {@class}.</p>
 *  <p>Calling
 *  {@link #close()}
 *  on the {@class} instance or
 *  {@link Lock#unlock()}
 *  on the wrapped {@code Lock} object inside the {@code try} block may cause
 *  unpredictable effects.</p>
 *
 *  @author Thomas Thrien - thomas.thrien@tquadrat.org
 *  @version $Id: AutoLock.java 1317 2026-12-03 10:30:24Z tquadrat $
 *  @since 0.1.0
 *
 *  @see java.util.concurrent.locks.Lock
 *
 *  @UMLGraph.link
 */
@ClassVersion( sourceVersion = "$Id: AutoLock.java 1317 2026-12-03 10:30:24Z tquadrat $" )
@API( status = STABLE, since = "0.1.0" )
public sealed interface AutoLock extends AutoCloseable
    permits AutoLockImpl
{
        /*---------------*\
    ====** Inner Classes **====================================================
        \*---------------*/
    /**
     *  <p>{@summary This exception is thrown when an operation fails.} The
     *
     *  @version $Id: AutoLock.java 1317 2026-12-03 10:30:24Z tquadrat $
     *  @author Thomas Thrien - thomas.thrien@tquadrat.org
     *  @UMLGraph.link
     *  @since 0.1.0
     */
    @SuppressWarnings( "InnerClassOfInterface" )
    @ClassVersion( sourceVersion = "$Id: AutoLock.java 1317 2026-12-03 10:30:24Z tquadrat $" )
    @API( status = STABLE, since = "0.1.0" )
    public static final class ExecutionFailedException extends WrapperException
    {
            /*------------------------*\
        ====** Static Initialisations **=======================================
            \*------------------------*/
        /**
         *  <p>{@summary The serial version UID for objects of this class:
         *  {@value}.}</p>
         *
         *  @hidden
         */
        @Serial
        private static final long serialVersionUID = 1L;

            /*--------------*\
        ====** Constructors **=================================================
            \*--------------*/
        /**
         *  <p>{@summary Creates a new instance of {@class} from the cause of
         *  the failure.}</p>
         *
         *  @param  cause   The failure cause.
         */
        public ExecutionFailedException( final Throwable cause ) { super( requireNonNullArgument( cause, "cause" ).getMessage(), cause, false ); }
    }   //  class ExecutionFailedException

        /*---------*\
    ====** Methods **==========================================================
        \*---------*/
    /**
     *  {@inheritDoc}
     */
    @Override
    public void close();

    /**
     *  <p>{@summary Evaluates the given
     *  {@link Constraint}
     *  after obtaining the lock, and returns its result.}</p>
     *  <p>Any
     *  {@link Exception}
     *  thrown by the constraint will be caught and wrapped into an
     *  {@link ExecutionFailedException}, but instances of
     *  {@link Error}
     *  will pass through.</p>
     *
     *  @param  constraint    The constraint
     *  @return The evaluation result.
     *  @throws ExecutionFailedException    The evaluation failed for some
     *      reason.
     */
    @SuppressWarnings( "BooleanMethodNameMustStartWithQuestion" )
    public boolean evaluate( final Constraint constraint ) throws ExecutionFailedException;

    /**
     *  <p>{@summary Executes the given action after obtaining the lock.}</p>
     *  <p>Any
     *  {@link Exception}
     *  thrown by the action will be caught and wrapped into an
     *  {@link ExecutionFailedException}, but instances of
     *  {@link Error}
     *  will pass through.</p>
     *
     *  @param  action  The action.
     *  @throws ExecutionFailedException    The action failed for some reason.
     *  @deprecated Use
     *      {@link #perform(Action)}
     *      instead; basically this method was renamed to avoid the unintended
     *      use of
     *      {@link #execute(Operation)}
     *      when an
     *      {@link Action}
     *      should be used instead.
     */
    @Deprecated( since = "0.25.3", forRemoval = true )
    @API( status = DEPRECATED, since = "0.1.0" )
    public default void execute( final Action action ) throws ExecutionFailedException
    {
        perform( action );
    }   //  execute()

    /**
     *  <p>{@summary Executes the given operation after obtaining the lock, and
     *  returns its result.}</p>
     *  <p>Any
     *  {@link Exception}
     *  thrown by the operation will be caught and wrapped into an
     *  {@link ExecutionFailedException}, but instances of
     *  {@link Error}
     *  will pass through.</p>
     *
     *  @param  <R> The type of the operation's result.
     *  @param  operation   The operation.
     *  @return An instance of
     *      {@link Optional}
     *      that holds the result of the operation.
     *  @throws ExecutionFailedException    The operation failed for some
     *      reason.
     */
    public <R> Optional<R> execute( final Operation<? extends R> operation ) throws ExecutionFailedException;

    /**
     *  <p>{@summary Returns the wrapped lock.}</p>
     *
     *  @return The wrapped lock.
     */
    public Lock getWrappedLockInstance();

    /**
     *  <p>{@summary Calls
     *  {@link Lock#lock() lock()}
     *  on the wrapped
     *  {@link Lock}
     *  instance.}</p>
     *
     *  @return The reference to this {@code AutoLock} instance.
     */
    public AutoLock lock();

    /**
     *  <p>{@summary Calls
     *  {@link Lock#lockInterruptibly() lockInterruptibly()}
     *  on the wrapped
     *  {@link Lock}
     *  instance.}</p>
     *
     *  @return The reference to this {@code AutoLock} instance.
     *  @throws InterruptedException The current thread was interrupted while
     *      acquiring the lock (and interruption of lock acquisition is
     *      supported).
     */
    public AutoLock lockInterruptibly() throws InterruptedException;

    /**
     *  <p>{@summary Returns a new
     *  {@link Condition}
     *  instance that is bound to the instance of
     *  {@link Lock}
     *  that is wrapped by this {@code AutoLock} instance.}</p>
     *
     *  @return The new condition.
     *  @throws UnsupportedOperationException   The wrapped lock's
     *      implementation does not support conditions.
     *
     *  @see  java.util.concurrent.locks.Lock#newCondition()
     */
    public Condition newCondition();

    /**
     *  <p>{@summary Creates a new {@code AutoLock} instance with an internal
     *  lock object.}</p>
     *
     *  @return The new instance.
     */
    @API( status = STABLE, since = "0.0.5" )
    public static AutoLock of() { return new AutoLockImpl(); }

    /**
     *  <p>{@summary Creates a new {@code AutoLock} instance from the given
     *  {@link Lock}
     *  instance.}</p>
     *
     *  @param  lock    The wrapped lock.
     *  @return The new instance.
     */
    @API( status = STABLE, since = "0.0.5" )
    public static AutoLock of( final Lock lock ) { return new AutoLockImpl( lock ); }

    /**
     *  <p>{@summary Performs the given action after obtaining the lock.}</p>
     *  <p>This differs from
     *  {@link #execute(Operation)}
     *  as
     *  {@link Action}
     *  does not return something, and a warning regarding &quot;Result of
     *  assignment expression used&quot; can be avoided in case the
     *  {@code action} is used to set an attribute.</p>
     *  <p>Any
     *  {@link Exception}
     *  thrown by the action will be caught and wrapped into an
     *  {@link ExecutionFailedException}, but instances of
     *  {@link Error}
     *  will pass through.</p>
     *
     *  @param  action  The action.
     *  @throws ExecutionFailedException    The action failed for some reason.
     */
    public void perform( final Action action ) throws ExecutionFailedException;
}
//  interface AutoLock

/*
 *  End of File
 */