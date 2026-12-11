/*
 * ============================================================================
 *  Copyright © 2002-2026 by Thomas Thrien.
 *  All Rights Reserved.
 * ============================================================================
 *  Licensed to the public under the agreements of the GNU Lesser General Public
 *  License, version 3.0 (the "License"). You may obtain a copy of the License at
 *
 *       http://www.gnu.org/licenses/lgpl.html
 *
 *  Unless required by applicable law or agreed to in writing, software
 *  distributed under the License is distributed on an "AS IS" BASIS, WITHOUT
 *  WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied. See the
 *  License for the specific language governing permissions and limitations
 *  under the License.
 */

package org.tquadrat.foundation.lang.internal;

import static org.apiguardian.api.API.Status.INTERNAL;
import static org.tquadrat.foundation.lang.Objects.requireNonNullArgument;

import java.util.Optional;
import java.util.concurrent.locks.Lock;

import org.apiguardian.api.API;
import org.tquadrat.foundation.annotation.ClassVersion;
import org.tquadrat.foundation.annotation.NotRecord;
import org.tquadrat.foundation.lang.Action;
import org.tquadrat.foundation.lang.AutoLock;
import org.tquadrat.foundation.lang.AutoLock.ExecutionFailedException;
import org.tquadrat.foundation.lang.Constraint;
import org.tquadrat.foundation.lang.LockExecutor;
import org.tquadrat.foundation.lang.Operation;

/**
 *  <p>{@summary The implementation of
 *  {@link LockExecutor}.}</p>
 *
 *  @version $Id: LockExecutorImpl.java 1317 2026-12-03 10:30:24Z tquadrat $
 *  @author Thomas Thrien - thomas.thrien@tquadrat.org
 *  @UMLGraph.link
 *  @since 0.1.0
 */
@ClassVersion( sourceVersion = "$Id: LockExecutorImpl.java 1317 2026-12-03 10:30:24Z tquadrat $" )
@API( status = INTERNAL, since = "0.1.0" )
@NotRecord
public final class LockExecutorImpl implements LockExecutor
{
        /*------------*\
    ====** Attributes **=======================================================
        \*------------*/
    /**
     *  <p>{@summary The lock.}</p>
     */
    private final AutoLock m_Lock;

        /*--------------*\
    ====** Constructors **=====================================================
        \*--------------*/
    /**
     *  <p>{@summary {@constructor}}</p>
     *
     *  @param  lock    The lock.
     */
    private LockExecutorImpl( final AutoLock lock )
    {
        m_Lock = lock;
    }   //  LockExecutorImpl()

        /*---------*\
    ====** Methods **==========================================================
        \*---------*/
    /**
     * {@inheritDoc}
     */
    @Override
    public boolean evaluate( final Constraint constraint ) throws ExecutionFailedException
    {
        final var retValue = m_Lock.evaluate( constraint );

        //---* Done *----------------------------------------------------------
        return retValue;
    }   //  execute()

    /**
     * {@inheritDoc}
     */
    @Override
    public <T> Optional<T> execute( final Operation<T> operation ) throws ExecutionFailedException
    {
        final var retValue = m_Lock.execute( operation );

        //---* Done *----------------------------------------------------------
        return retValue;
    }   //  execute()

    /**
     *  <p>{@summary Creates a new {@class} from the given
     *  {@link Lock}
     *  instance.}</p>
     *
     *  @param  lock    The lock.
     *  @return The new {@code LockExecutor}.
     */
    public static final LockExecutor of( final Lock lock )
    {
        final var autoLock = AutoLock.of( lock );
        final var retValue = new LockExecutorImpl( autoLock );

        //---* Done *----------------------------------------------------------
        return retValue;
    }   //  of()

    /**
     *  <p>{@summary Creates a new {@class} from the given
     *  {@link AutoLock}
     *  instance.}</p>
     *
     *  @param  lock    The lock.
     *  @return The new {@code LockExecutor}.
     */
    public static final LockExecutor of( final AutoLock lock )
    {
        final var retValue = new LockExecutorImpl( requireNonNullArgument( lock, "lock" ) );

        //---* Done *----------------------------------------------------------
        return retValue;
    }   //  of()

    /**
     * {@inheritDoc}
     */
    @Override
    public void perform( final Action action ) throws ExecutionFailedException { m_Lock.perform( action ); }
}
//  class LockExecutorImpl

/*
 *  End of File
 */