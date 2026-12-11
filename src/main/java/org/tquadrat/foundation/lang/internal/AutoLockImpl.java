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

package org.tquadrat.foundation.lang.internal;

import static org.apiguardian.api.API.Status.INTERNAL;
import static org.tquadrat.foundation.lang.Objects.requireNonNullArgument;

import java.util.Optional;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

import org.apiguardian.api.API;
import org.tquadrat.foundation.annotation.ClassVersion;
import org.tquadrat.foundation.annotation.NotRecord;
import org.tquadrat.foundation.lang.Action;
import org.tquadrat.foundation.lang.AutoLock;
import org.tquadrat.foundation.lang.Constraint;
import org.tquadrat.foundation.lang.Operation;

/**
 *  <p>{@summary The implementation of
 *  {@link AutoLock}.}</p>
 *
 *  @author Thomas Thrien - thomas.thrien@tquadrat.org
 *  @version $Id: AutoLockImpl.java 1317 2026-12-03 10:30:24Z tquadrat $
 *  @since 0.1.0
 *
 *  @see java.util.concurrent.locks.Lock
 *
 *  @UMLGraph.link
 */
@ClassVersion( sourceVersion = "$Id: AutoLockImpl.java 1317 2026-12-03 10:30:24Z tquadrat $" )
@API( status = INTERNAL, since = "0.1.0" )
@NotRecord
public final class AutoLockImpl implements AutoLock
{
        /*------------*\
    ====** Attributes **=======================================================
        \*------------*/
    /**
     *  <p>{@summary The wrapped lock.}</p>
     */
    private final Lock m_Lock;

        /*--------------*\
    ====** Constructors **=====================================================
        \*--------------*/
    /**
     *  <p>{@summary {@constructor}}</p>
     *
     *  @param  lock    The wrapped lock.
     */
    public AutoLockImpl( final Lock lock )
    {
        super();
        m_Lock = requireNonNullArgument( lock, "lock" );
    }   //  AutoLockImpl()

    /**
     *  <p>{@summary Creates a new {@class} instance with an internal lock
     *  object.}</p>
     */
    public AutoLockImpl() { this( new ReentrantLock() ); }

        /*---------*\
    ====** Methods **==========================================================
        \*---------*/
    /**
     *  {@inheritDoc}
     */
    @SuppressWarnings( "ProhibitedExceptionCaught" )
    @Override
    public final void close()
    {
        try
        {
            m_Lock.unlock();
        }
        catch( final IllegalMonitorStateException _ ) { /* Deliberately ignored */ }
    }   //  close()

    /**
     *  {@inheritDoc}
     */
    @Override
    public final boolean evaluate( final Constraint constraint ) throws ExecutionFailedException
    {
        requireNonNullArgument( constraint, "condition" );
        final boolean retValue;
        try( final var _ = lock() )
        {
            retValue = constraint.evaluate();
        }
        /*
         * Catching java.lang.Exception is required here to wrap really all
         * thrown exceptions into an ExecutionFailedException.
         */
        catch( final Exception e )
        {
            throw new ExecutionFailedException( e );
        }

        //---* Done *----------------------------------------------------------
        return retValue;
    }   //  evaluate()

    /**
     * {@inheritDoc}
     */
    @Override
    public <R> Optional<R> execute( final Operation<? extends R> verification ) throws ExecutionFailedException
    {
        requireNonNullArgument( verification, "operation" );
        final Optional<R> retValue;
        try( final var _ = lock() )
        {
            retValue = Optional.ofNullable( verification.get() );
        }
        /*
         * Catching java.lang.Exception is required here to wrap really all
         * thrown exceptions into an ExecutionFailedException.
         */
        catch( final Exception e )
        {
            throw new ExecutionFailedException( e );
        }

        //---* Done *----------------------------------------------------------
        return retValue;
    }   //  execute()

    /**
     *  {@inheritDoc}
     */
    @Override
    public final Lock getWrappedLockInstance() { return m_Lock; }

    /**
     *  {@inheritDoc}
     */
    @SuppressWarnings( "LockAcquiredButNotSafelyReleased" )
    @Override
    public final AutoLock lock()
    {
        m_Lock.lock();

        //---* Done *----------------------------------------------------------
        return this;
    }   //  lock()

    /**
     *  {@inheritDoc}
     */
    @SuppressWarnings( "LockAcquiredButNotSafelyReleased" )
    @Override
    public final AutoLock lockInterruptibly() throws InterruptedException
    {
        m_Lock.lockInterruptibly();

        //---* Done *----------------------------------------------------------
        return this;
    }   //  lockInterruptibly()

    /**
     *  {@inheritDoc}
     */
    @Override
    public final Condition newCondition() { return m_Lock.newCondition(); }

    /**
     * {@inheritDoc}
     */
    @Override
    public void perform( final Action action ) throws ExecutionFailedException
    {
        requireNonNullArgument( action, "action" );
        try( final var _ = lock() )
        {
            action.run();
        }
        /*
         * Catching java.lang.Exception is required here to wrap really all
         * thrown exceptions into an ExecutionFailedException.
         */
        catch( final Exception e )
        {
            throw new ExecutionFailedException( e );
        }
    }   //  perform()
}
//  class AutoLockImpl

/*
 *  End of File
 */